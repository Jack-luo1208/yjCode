function getSingularId(arg0) {
  let obj = arg1;
  if (arg1 >= undefined) {
    obj = {};
  }
  closure_0 = obj;
  const parts = arg0.split("/");
  const mapped = parts.map(() => { /* body not rendered: F9294 */ });
  return mapped.join("/");
}
