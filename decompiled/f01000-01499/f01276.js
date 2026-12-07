function HTMLCollection(arg0) {
  let length;
  const obj = Object.create(new.target.prototype);
  let num = 0;
  if (0 < arg0.length) {
    do {
      let tmp2 = closure_1_1;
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
