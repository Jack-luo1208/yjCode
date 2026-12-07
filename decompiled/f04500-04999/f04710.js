function Location() {
  let tmp = arg0;
  const prototype = new.target.prototype;
  if (arg0 >= undefined) {
    tmp = null;
  }
  closure_0 = undefined;
  const uRL = new URL(tmp);
  closure_0 = uRL;
  uRL.username = "";
  const obj1 = Object.create(prototype);
  uRL.password = "";
  const url = { hash: { get() { /* body not rendered: F8582 */ }, set() { /* body not rendered: F8583 */ }, enumerable: true }, host: { get() { /* body not rendered: F8584 */ }, set() { /* body not rendered: F8585 */ }, enumerable: true }, hostname: { get() { /* body not rendered: F8586 */ }, set() { /* body not rendered: F8587 */ }, enumerable: true }, href: { get() { /* body not rendered: F8588 */ }, set() { /* body not rendered: F8589 */ }, enumerable: true }, origin: { get() { /* body not rendered: F8590 */ }, enumerable: true }, pathname: { get() { /* body not rendered: F8591 */ }, set() { /* body not rendered: F8592 */ }, enumerable: true }, port: { get() { /* body not rendered: F8593 */ }, set() { /* body not rendered: F8594 */ }, enumerable: true }, protocol: { get() { /* body not rendered: F8595 */ }, set() { /* body not rendered: F8596 */ }, enumerable: true }, search: { get() { /* body not rendered: F8597 */ }, set() { /* body not rendered: F8598 */ }, enumerable: true }, ancestorOrigins: { get() { /* body not rendered: F8599 */ }, enumerable: true }, assign: { value: function assign() { /* body not rendered: F8600 */ }, enumerable: true }, reload: { value: function reload() { /* body not rendered: F8601 */ }, enumerable: true }, replace: { value: function replace() { /* body not rendered: F8602 */ }, enumerable: true }, toString: { value: function toString() { /* body not rendered: F8603 */ }, enumerable: true } };
  url[Symbol.for("Expo.privateCustomInspect")] = { value() { /* body not rendered: F8604 */ } };
  Object.defineProperties(obj1, url);
  return obj1;
}
