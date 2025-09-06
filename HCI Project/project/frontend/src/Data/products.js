const url = "http://localhost:5000/api/products";

const res = await fetch(url);
console.log(res);
const raw_data = await res.json();
//console.log(raw_data);

//const  data = JSON.parse(raw_data);

export default raw_data;