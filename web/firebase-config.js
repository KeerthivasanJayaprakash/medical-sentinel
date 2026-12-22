const firebaseConfig = {
  apiKey: "AIzaSyAplN0CUPPIaI6XMrSKktySlMhiRQnYoq8",
  authDomain: "medicalsentinel-a33a0.firebaseapp.com",
  databaseURL: "https://medicalsentinel-a33a0-default-rtdb.asia-southeast1.firebasedatabase.app",
  projectId: "medicalsentinel-a33a0",
  storageBucket: "medicalsentinel-a33a0.firebasestorage.app",
  messagingSenderId: "250557036128",
  appId: "1:250557036128:web:4e941b598ffd850ba9f505",
  measurementId: "G-ZG367LD1FJ"
};

firebase.initializeApp(firebaseConfig);
const auth = firebase.auth();
const db = firebase.database();
