function _installSetStateHooks() {
  closure_0 = this;
  ({ props: closure_1, state: closure_2 } = this);
  const obj = { get() { /* body not rendered: F8265 */ }, set() { /* body not rendered: F8266 */ } };
  Object.defineProperty(this, "props", obj);
  const obj1 = { get() { /* body not rendered: F8267 */ }, set() { /* body not rendered: F8268 */ } };
  Object.defineProperty(this, "state", obj1);
}
