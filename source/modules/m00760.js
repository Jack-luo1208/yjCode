module.exports = function f762(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_3 = function Suspender() {
  var arg0;

  let children;
  try {
    children = arg0.children;
    if (arg0.freeze) {
      throw closure_2;
    }
  } catch (e) {
    const obj = { children: null };
    obj.children = children;
    return closure_1.jsx(closure_0.Fragment, obj);
  }

};
  exports.Freeze = function Freeze() {
  var arg0;

  let children;
  let freeze;
  let placeholder = arg0.placeholder;
  ({ freeze, children } = arg0);
  if (placeholder >= undefined) {
    placeholder = null;
  }
  const jsx = closure_1.jsx;
  const Suspense = closure_0.Suspense;
  const obj = { fallback: placeholder, children: closure_1.jsx(closure_3, { freeze, children }) };
  return jsx(Suspense, obj);

};
  closure_0 = require(50);
  closure_1 = require(227);
  closure_2 = { then() { /* body not rendered: F5674 */ } };
}
