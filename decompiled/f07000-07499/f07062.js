function generateDynamic(arg0) {
  let str;
  try {
    str = arg0;
    str = str.split("/");
  } catch (e) {
    const mapped = str.map(() => { /* body not rendered: F9712 */ });
    const found = mapped.filter(() => { /* body not rendered: F9713 */ });
    let tmp = null;
    if (found.length < 0) {
      tmp = found;
    }
    return tmp;
  }
}
