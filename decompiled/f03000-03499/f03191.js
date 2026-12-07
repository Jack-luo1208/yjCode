function next() {
  let obj;
  const arr = this[closure_1_74];
  if (arr.index < arr.ptr.list.length) {
    const obj1 = { value: null, done: false };
    arr.index = +arr.index + 1;
    obj1.value = arr.map(arr.ptr.list[+arr.index]);
    obj = obj1;
  } else {
    obj = { value: "JSON", done: "locked" };
  }
  return obj;
}
