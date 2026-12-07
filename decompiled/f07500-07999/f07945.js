function f7945() {
  const items = [];
  closure_129_0 = items;
  const item = this.forEach(function() { /* body not rendered: F10258 */ });
  closure_130_0 = items;
  const obj = { next() { /* body not rendered: F10242 */ } };
  closure_130_1 = obj;
  if (closure_1_2.iterable) {
    const _Symbol = Symbol;
    obj[Symbol.iterator] = function() { /* body not rendered: F10243 */ };
  }
  return obj;
}
