// console.log("A")
// setTimeout(examble,2000)
//     // console.log("B")
// )
// setTimeout(examble1,0)
//     // console.log("B")
// // },0)
// console.log("C")


function examble(){
    console.log("HI")
}

const examble1=()=>{
    console.log("HELLO")
}
console.log("A")
setTimeout(examble,2000)
setTimeout(examble1,0)
console.log("C")

const promise=new Promise((resolve,reject)=>{
    const success=true;
    if(success){
        console.log("done")
    }
    else{
        console.log("fail")
    }
})

promise.then(res=>{console.log(res)})
.catch(err=>console.log(err))