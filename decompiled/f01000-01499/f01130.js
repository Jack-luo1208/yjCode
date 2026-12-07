function f1130(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  const obj = { enumerable: true, get() { /* body not rendered: F7341 */ } };
  Object.defineProperty(arg5, "EncodingType", obj);
  const obj1 = { enumerable: true, get() { /* body not rendered: F7342 */ } };
  Object.defineProperty(arg5, "FileMode", obj1);
  closure_0 = { UTF8: "utf8", Base64: "base64" };
  closure_1 = { ReadWrite: "rw", ReadOnly: "r", WriteOnly: "w", Append: "wa", Truncate: "wt" };
}
