function f9569(arg0) {
  let tmp = !("key" in arg0) || typeof arg0.key !== "string";
  if (!tmp) {
    let hasItem;
    const obj = closure_1_0;
    if (closure_1_0 != null) {
      hasItem = obj.includes(arg0.name);
    }
    tmp = !hasItem;
  }
  return tmp;
}
