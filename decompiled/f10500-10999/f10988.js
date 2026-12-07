function f10988(arg0) {
  let found;
  const str = arg0.name;
  const formatted = str.toLowerCase();
  let hasItem = formatted.includes(closure_1_0);
  const tmp2 = closure_1_0;
  if (!hasItem) {
    const str2 = arg0.baseUrl;
    const formatted1 = str2.toLowerCase();
    hasItem = formatted1.includes(tmp2);
  }
  const obj1 = {};
  HermesBuiltin.arraySpread(obj1, arg0);
  const models = arg0.models;
  if (hasItem) {
    found = models;
  } else {
    found = models.filter(function() { /* body not rendered: F11199 */ });
  }
  obj1.models = found;
  return obj1;
}
