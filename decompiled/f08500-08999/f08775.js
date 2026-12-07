function f8775(arg0) {
  let tmp = arg0.path === "";
  if (tmp) {
    const regex = arg0.regex;
    let isMatch = !regex;
    if (regex) {
      const regex2 = arg0.regex;
      isMatch = regex2.test("");
    }
    tmp = isMatch;
  }
  return tmp;
}
