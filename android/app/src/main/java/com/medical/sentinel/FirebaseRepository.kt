package com.medical.sentinel

import com.google.firebase.database.FirebaseDatabase

class FirebaseRepository(private val database: FirebaseDatabase = FirebaseDatabase.getInstance()) {
    fun saveProfile(uid:String,name:String,email:String,allergies:List<String>,role:String,onDone:(Boolean)->Unit={}){
        database.getReference("users").child(uid).setValue(ProfileData(name,email,allergies,role)).addOnCompleteListener{onDone(it.isSuccessful)}
    }
    fun loadProfile(uid:String,onLoaded:(ProfileData)->Unit){database.getReference("users").child(uid).get().addOnSuccessListener{onLoaded(it.getValue(ProfileData::class.java)?:ProfileData())}}
    fun saveMedication(uid:String,medication:Medication,onDone:(Boolean)->Unit={}){database.getReference("medications").child(uid).push().setValue(medication).addOnCompleteListener{onDone(it.isSuccessful)}}
    fun saveAlert(uid:String,alert:RiskAlert,onDone:(Boolean)->Unit={}){database.getReference("alerts").child(uid).push().setValue(alert).addOnCompleteListener{onDone(it.isSuccessful)}}
    fun loadMedications(uid:String,onLoaded:(List<Medication>)->Unit){database.getReference("medications").child(uid).get().addOnSuccessListener{s->val result=mutableListOf<Medication>();s.children.forEach{it.getValue(Medication::class.java)?.let(result::add)};onLoaded(result)}}
    fun loadAlerts(uid:String,onLoaded:(List<RiskAlert>)->Unit){database.getReference("alerts").child(uid).get().addOnSuccessListener{s->val result=mutableListOf<RiskAlert>();s.children.forEach{it.getValue(RiskAlert::class.java)?.let(result::add)};onLoaded(result)}}
}
