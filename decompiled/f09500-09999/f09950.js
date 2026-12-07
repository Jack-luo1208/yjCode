function buildPlan() {
  closure_14(null);
  closure_17(null);
  const parsed = JSON.parse(closure_12);
  const tmp = closure_14;
  if (parsed) {
    const _Array = Array;
    if (Array.isArray(parsed.rules)) {
      const obj = { adds: null, overwrites: null, rejected: null };
      obj.adds = [];
      obj.overwrites = [];
      obj.rejected = [];
      closure_0 = obj;
      const rules = parsed.rules;
      function _loop() { /* body not rendered: F10973 */ }
      const iter = rules[Symbol.iterator]();
      while (iter < undefined) {
        closure_1 = iter.next();
        continue;
      }
      closure_16(obj);
    }
  }
  tmp(closure_1("knowledge.rules.parseError"));
}
