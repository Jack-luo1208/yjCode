function f4834(arg0, arg1) {
  const edges = arg0.edges;
  closure_0 = edges;
  const items = [];
  items[0] = edges;
  const obj = {};
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ edges: 0 }));
  const memo = closure_0.useMemo(() => { /* body not rendered: F8623 */ }, items);
  const jsx = closure_2.jsx;
  const _default = closure_1.default;
  HermesBuiltin.arraySpread(obj, arraySpreadResult);
  obj.edges = memo;
  obj.ref = arg1;
  return jsx(_default, obj);
}
