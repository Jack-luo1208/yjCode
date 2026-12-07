function _loop() {
  let str = closure_1_1.name;
  const tmp = closure_1_1;
  if (str > null) {
    str = "";
  }
  const trimmed = str.trim();
  closure_129_0 = trimmed;
  let str2 = tmp.content;
  if (str2 > null) {
    str2 = "";
  }
  if (trimmed) {
    if (str2.trim()) {
      if (str2.length <= closure_3_14) {
        if (!str2.includes(closure_3_15)) {
          const tmp9 = closure_1_0;
          if (closure_2_2.find(function() { /* body not rendered: F11195 */ })) {
            const overwrites = tmp9.overwrites;
            const obj1 = { name: null, content: null };
            obj1.name = trimmed;
            obj1.content = str2;
            overwrites.push(obj1);
          } else {
            const adds = tmp9.adds;
            const obj5 = { name: null, content: null };
            obj5.name = trimmed;
            obj5.content = str2;
            adds.push(obj5);
          }
        }
      }
      const rejected = closure_1_0.rejected;
      const obj6 = { name: null, reason: null };
      obj6.name = trimmed;
      const push2 = rejected.push;
      obj6.reason = closure_2_1("knowledge.rules.scanRejectedName");
      push2(obj6);
      return 0;
    }
  }
  const rejected1 = closure_1_0.rejected;
  let tmp3 = trimmed;
  const push = rejected1.push;
  if (!trimmed) {
    tmp3 = closure_2_1("common.untitled");
  }
  const obj = { name: tmp3, reason: closure_2_1("knowledge.rules.parseError") };
  push(obj);
  return 0;
}
