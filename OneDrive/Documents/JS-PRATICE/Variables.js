
console.log("Script has started running...");

// function examplevar() {
//     var name = "Ankit";
//     if (true) {
//         var name = "Vaibhavi";
//         console.log(name); // Should print
//     }
//     console.log(name);     // Should print
// }

//examplevar(); // <--- MAKE SURE THIS LINE EXISTS

// function exampleLet(){
//     let name="Ankit";
//     if(true){
//         let name="Vaibhavi";
//         console.log(name); // Should print Vaibhavi
//     }
//     console.log(name); // Should print Ankit
// }
// exampleLet(); // <--- MAKE SURE THIS LINE EXISTS


// function exampleConst(){
//     const name="Ankit";
//     if(true){
//         const name="Vaibhavi";
//         console.log(name); // Should print Vaibhavi
//     }
//     console.log(name); // Should print Ankit
// }
// exampleConst(); // <--- MAKE SURE THIS LINE EXISTS

// var globalVariable = "I am global";
// function showglobalVariable() {
//     console.log(globalVariable);
// }
// showglobalVariable(); // Should print "I am global"

function showlocalVariable() {
    var localVariable = "I am local";
    console.log(localVariable); // Should print "I am local"
}
 showlocalVariable();
 console.log(localVariable); // Should print "undefined" because localVariable is not defined outside the function