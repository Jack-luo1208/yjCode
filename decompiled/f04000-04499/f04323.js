function Enum(arg0) {
  const obj1 = Object.create(closure_1_2);
  for (const key10008 in arg0) {
    let tmp6Result;
    let tmp5 = key10008;
    let tmp6 = closure_1_0;
    let call = closure_1_0.call;
    if (tmp == call) {
      tmp6Result = tmp6(key10008);
    } else {
      tmp6Result = call(arg0, key10008);
    }
    if (!tmp6Result) {
      continue;
    } else {
      let _Object = Object;
      let obj = { value: null };
      obj.value = arg0[key10008];
      let definePropertyResult = Object.defineProperty(obj1, key10008, obj);
      continue;
    }
    continue;
  }
  return Object.freeze(obj1);
}
