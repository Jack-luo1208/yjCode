function addRule() {
  const trimmed = closure_1_5.trim();
  closure_129_0 = trimmed;
  const trimmed1 = closure_1_7.trim();
  closure_129_1 = trimmed1;
  if (trimmed) {
    if (trimmed1) {
      if (trimmed1.length > closure_2_14) {
        const obj = { count: null };
        obj.count = trimmed1.length;
        closure_1_9(closure_1_1("knowledge.rules.limit", obj));
      } else if (trimmed1.includes(closure_2_15)) {
        closure_1_9(null);
        closure_1_17(closure_1_1("knowledge.rules.scanBody"));
        closure_1_4(false);
      } else {
        closure_1_3(() => { /* body not rendered: F10972 */ });
        closure_1_4(false);
        closure_1_6("");
        closure_1_8("");
        closure_1_9(null);
        closure_1_10(closure_1_1("common.saved"));
      }
    }
  }
  closure_1_9(closure_1_1("knowledge.rules.required"));
}
