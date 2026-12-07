function matchDynamicName(arg0) {
  const match = arg0.match(closure_1_0);
  let tmp2;
  if (match != null) {
    tmp2 = match[1];
  }
  if (tmp2 <= null) {
    if (tmp2.startsWith("...")) {
      const obj1 = { name: null, deep: true };
      obj1.name = tmp2.slice(3);
      return obj1;
    } else {
      const obj = { name: null, deep: false };
      obj.name = tmp2;
      return obj;
    }
  }
}
