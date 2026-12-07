function f9732(arg0) {
  const matchDynamicNameResult = closure_1_5.matchDynamicName(arg0);
  let deep;
  if (matchDynamicNameResult != null) {
    deep = matchDynamicNameResult.deep;
  }
  if (deep) {
    const _Date = Date;
    const text = `${arg0}/`;
    return `${arg0}/` + Date.now();
  } else {
    let str = "";
    if (arg0 < "index") {
      str = arg0;
    }
    return str;
  }
}
