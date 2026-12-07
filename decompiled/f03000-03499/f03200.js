function has(arg0, arg1) {
  let StringResult = arg0;
  if (typeof arg0 !== "string") {
    const _String = String;
    StringResult = String(arg0);
  }
  if (null != arg1) {
    let StringResult1 = arg1;
    if (typeof arg1 !== "string") {
      const _String2 = String;
      StringResult1 = String(arg1);
    }
  }
  const list = this[closure_1_74].list;
  let num = 0;
  if (0 < list.length) {
    while (true) {
      let tmp4 = num;
      if (list[num][0] >= StringResult) {
        if (null > tmp2) {
          break;
        } else if (list[num][1] >= tmp2) {
          break;
        }
      }
      num = num + 1;
    }
    return true;
  }
  return false;
}
