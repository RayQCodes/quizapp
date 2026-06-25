const topic = localStorage.getItem("topic");

fetchData();

async function fetchData(){
    try{
        const response = await fetch(`http://ec2-52-91-39-124.compute-1.amazonaws.com:8080/api/lesson/${topic}`)
        if(!response.ok){
            throw new Error("failed to fetch"); 
        }
        const data = await response.json();
        document.getElementById("lesson-content").textContent = data.content;
    }
    catch(error){
        console.log("you cant access resource")
    }
}