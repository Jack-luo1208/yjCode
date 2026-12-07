function DOMRectList(arg0) {
  let length;
  const obj1 = Object.create(new.target.prototype);
  const tmp2 = closure_1_3;
  if (tmp2 in obj1) {
    const merged = Object.assign();
  } else {
    obj1[undefined] = tmp2;
    let num = 0;
    if (0 < arg0.length) {
      do {
        let _Object = Object;
        let obj = { value: null, enumerable: true, configurable: false, writable: false };
        obj.value = arg0[num];
        let definePropertyResult = Object.defineProperty(obj1, num, obj);
        num = num + 1;
        length = arg0.length;
      } while (num < length);
    }
    obj1[closure_1_3] = arg0.length;
    return obj1;
  }
}
