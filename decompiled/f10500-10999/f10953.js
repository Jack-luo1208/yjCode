function f10953(arg0) {
  let tmp = arg0.role === "user";
  if (tmp) {
    const str = arg0.content;
    tmp = str.trim().length > 0;
  }
  return tmp;
}
