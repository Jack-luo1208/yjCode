function defineLazyObjectProperty(arg0, arg1, arg2) {
  closure_0 = arg0;
  closure_1 = arg1;
  closure_2 = arg2.get;
  closure_3 = arg2.enumerable !== false;
  closure_4 = arg2.writable !== false;
  closure_6 = false;
  const obj = { get: function getValue() { /* body not rendered: F7682 */ }, set: function setValue() { /* body not rendered: F7683 */ }, configurable: true, enumerable: arg2.enumerable !== false };
  Object.defineProperty(arg0, arg1, obj);
}
