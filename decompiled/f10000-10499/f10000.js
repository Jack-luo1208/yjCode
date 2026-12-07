function validate() {
  const obj = {};
  if (!closure_1_8.trim()) {
    obj.name = closure_1_1("providers.validationName");
  }
  const obj2 = /^https?:\/\/.+/i;
  if (!obj2.test(closure_1_10.trim())) {
    obj.baseUrl = closure_1_1("providers.validationUrl");
  }
  if (!closure_1_12.trim()) {
    const tmp3 = closure_1_14;
    if (!tmp3) {
      if (closure_1_32.requiresKey) {
        obj.apiKey = closure_1_1("providers.validationKey");
      }
    }
  }
  const tmp6 = arg0;
  if (tmp6) {
    if (!obj.baseUrl) {
      if (closure_1_17.some(function() { /* body not rendered: F11008 */ })) {
        obj.baseUrl = closure_1_1("providers.duplicate");
      }
    }
  }
  if (arg0) {
    if (closure_1_24.length >= 0) {
      obj.models = closure_1_1("providers.modelRequired");
    }
  }
  closure_1_16(obj);
  return Object.keys(obj).length === 0;
}
