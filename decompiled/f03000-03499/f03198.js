function get(arg0) {
  let StringResult = arg0;
  if (typeof arg0 !== "string") {
    const _String = String;
    StringResult = String(arg0);
  }
  const list = this[closure_1_74].list;
  let num = 0;
  if (0 < list.length) {
    while (list[num][0] < StringResult) {
      num = num + 1;
    }
    return list[num][1];
  }
  return null;
}
