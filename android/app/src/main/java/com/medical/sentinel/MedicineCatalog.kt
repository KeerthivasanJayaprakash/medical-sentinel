package com.medical.sentinel

data class Medicine(val id:String,val genericName:String,val aliases:List<String>,val ingredient:String,val drugClass:String,val isAntibiotic:Boolean=false,val antibioticClass:String?=null)
data class Medication(var name:String,var strength:String="",var frequency:String="",var durationDays:Int=0,var prescriber:String="",var facility:String="",var startDate:String="",var confidence:Float=1f,var confirmed:Boolean=false)
data class RiskAlert(val type:String="",val severity:String="",val title:String="",val explanation:String="")

object MedicineCatalog {
    val all=listOf(
        Medicine("amoxicillin","Amoxicillin",listOf("amox"),"amoxicillin","penicillin antibiotic",true,"penicillin"),
        Medicine("azithromycin","Azithromycin",listOf("azithro"),"azithromycin","macrolide antibiotic",true,"macrolide"),
        Medicine("ciprofloxacin","Ciprofloxacin",listOf("cipro"),"ciprofloxacin","fluoroquinolone antibiotic",true,"fluoroquinolone"),
        Medicine("warfarin","Warfarin",listOf("coumadin"),"warfarin","anticoagulant"),
        Medicine("ibuprofen","Ibuprofen",listOf("brufen","advil"),"ibuprofen","NSAID pain reliever"),
        Medicine("paracetamol","Paracetamol",listOf("acetaminophen","crocin","tylenol"),"paracetamol","pain reliever"),
        Medicine("metformin","Metformin",listOf("glycomet"),"metformin","antidiabetic"),
        Medicine("amlodipine","Amlodipine",listOf(),"amlodipine","calcium channel blocker"),
        Medicine("simvastatin","Simvastatin",listOf("zocor"),"simvastatin","statin"),
        Medicine("clarithromycin","Clarithromycin",listOf("clarithro"),"clarithromycin","macrolide antibiotic",true,"macrolide")
    )
    fun find(value:String):Medicine? { val q=value.lowercase().trim(); return all.firstOrNull{it.genericName.lowercase()==q||it.id==q||it.aliases.any{a->a.lowercase()==q}} }
    fun suggestions(value:String)=all.filter{val q=value.lowercase();it.genericName.lowercase().contains(q)||it.aliases.any{a->a.contains(q)}}
}

object RiskEngine {
    private val interactions=mapOf(setOf("warfarin","azithromycin") to "Warfarin and azithromycin may increase bleeding risk.",setOf("warfarin","ciprofloxacin") to "Ciprofloxacin may increase the effect of warfarin.",setOf("simvastatin","clarithromycin") to "Clarithromycin may increase simvastatin exposure.",setOf("ibuprofen","warfarin") to "Ibuprofen and warfarin can both contribute to bleeding risk.")
    fun analyze(current:List<Medication>,history:List<Medication>,allergies:List<String>):List<RiskAlert>{
        val out=mutableListOf<RiskAlert>(); val meds=current.mapNotNull{MedicineCatalog.find(it.name)}
        meds.forEachIndexed{index,m->if(allergies.any{a->a.lowercase().contains("penicillin")&&m.drugClass=="penicillin antibiotic"||a.lowercase().contains("sulfa")&&m.drugClass.contains("sulfonamide")})out+=RiskAlert("allergy","high","Possible allergy conflict: ${m.genericName}","${m.genericName} belongs to a medicine group listed in the patient allergy profile.")
            meds.drop(index+1).forEach{o->if(m.ingredient==o.ingredient)out+=RiskAlert("duplicate","high","Duplicate active ingredient","${m.genericName} and ${o.genericName} contain the same active ingredient.");interactions[setOf(m.id,o.id)]?.let{out+=RiskAlert("interaction","high","Possible drug interaction",it)}}}
        current.forEach{med->MedicineCatalog.find(med.name)?.let{m->if(m.isAntibiotic&&med.durationDays>14)out+=RiskAlert("antibiotic","medium","Long antibiotic course","${m.genericName} is recorded for ${med.durationDays} days; confirm the indication and duration.");val repeated=history.any{h->h.isAntibiotic(m)&&h.antibioticClass(m)==m.antibioticClass};if(m.isAntibiotic&&repeated)out+=RiskAlert("antibiotic","medium","Repeated antibiotic class","A previous ${m.antibioticClass} course was recorded; review antibiotic stewardship.")}}
        return out
    }
    private fun Medication.isAntibiotic(m:Medicine)=m.isAntibiotic
    private fun Medication.antibioticClass(m:Medicine)=m.antibioticClass
}
