function f11173(arg0) {
  let tmp = arg0;
  const _Boolean = Boolean;
  if (arg0) {
    tmp = typeof arg0 === "object";
  }
  if (tmp) {
    tmp = typeof arg0.id === "string";
  }
  if (tmp) {
    let tmp2 = arg0.role === "user";
    if (!tmp2) {
      tmp2 = arg0.role === "assistant";
    }
    tmp = tmp2;
  }
  if (tmp) {
    tmp = typeof arg0.content === "string";
  }
  return _Boolean(tmp);
}
