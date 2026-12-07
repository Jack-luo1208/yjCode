function f1059(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  closure_1 = function checkSerializable() { /* body not rendered: F7022 */ };
  const obj = { enumerable: true, get() { /* body not rendered: F7023 */ } };
  Object.defineProperty(arg5, "checkSerializable", obj);
  closure_0 = function checkSerializableWithoutCircularReference() { /* body not rendered: F7024 */ };
}
