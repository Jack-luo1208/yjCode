function f6428() {
  const obj = { uiViewClassName: "RCTView", validAttributes: null };
  const obj1 = { style: null };
  const obj5 = { display: null };
  const obj6 = { process() { /* body not rendered: F9371 */ } };
  obj5.display = obj6;
  obj1.style = obj5;
  obj.validAttributes = obj1;
  return obj;
}
