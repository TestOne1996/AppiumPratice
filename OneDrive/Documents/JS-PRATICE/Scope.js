
// var globalscope="I  am a global variable";
// function ShowGlobalScope() {
//     console.log(globalscope);
  
// }
// ShowGlobalScope();


function ShowLocalScope() {
    var localscope = "I am a local variable";
    console.log(localscope); //I am a local variable
}
ShowLocalScope();
console.log(localscope); //localscope is not defined