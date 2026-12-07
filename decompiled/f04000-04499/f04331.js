function EnumMirrored(arg0) {
  let num;
  const obj1 = Object.create(closure_1_3);
  const length = arg0.length;
  for (let num = 0; num < length; num = num + 1) {
    let _Object = Object;
    let obj = { value: null };
    obj.value = arg0[num];
    let definePropertyResult = Object.defineProperty(obj1, arg0[num], obj);
  }
  return Object.freeze(obj1);
}
