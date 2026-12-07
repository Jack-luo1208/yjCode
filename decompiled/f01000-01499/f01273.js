function createHTMLCollection(arg0) {
  let length;
  const tmp = closure_1_2;
  if (typeof closure_1_2 !== "function") {
    const merged = Object.assign();
  }
  const obj = Object.create(tmp.prototype);
  let num = 0;
  if (0 < arg0.length) {
    do {
      let tmp3 = closure_1_1;
      closure_1_1.value = arg0[num];
      let _Object = Object;
      let definePropertyResult = Object.defineProperty(obj, num, closure_1_1);
      num = num + 1;
      length = arg0.length;
    } while (num < length);
  }
  obj._length = arg0.length;
  return obj;
}
