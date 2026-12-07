function createRouteKeyMinter(arg0) {
  const key = arg0.key;
  closure_0 = key.slice("navigator:".length);
  closure_1 = arg0.routeKeySeq;
  const obj = { mint() { /* body not rendered: F8709 */ } };
  Object.defineProperty(obj, "routeKeySeq", { get: function routeKeySeq() { /* body not rendered: F8710 */ }, set: undefined });
  return obj;
}
