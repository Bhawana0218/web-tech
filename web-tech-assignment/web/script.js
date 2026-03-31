document.getElementById("myForm").addEventListener("submit", function(e) {
    e.preventDefault();

    let name = document.getElementById("name").value;

    if(name.length < 3){
        document.getElementById("message").innerText = "Name must be at least 3 characters";
    } else {
        document.getElementById("message").innerText = "Form Submitted Successfully!";
    }
});