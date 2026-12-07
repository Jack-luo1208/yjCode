function ServerContainer(arg0) {
  let _location;
  let children;
  closure_129_0 = undefined;
  ({ children, location: _location } = arg0);
  const obj = closure_1_3();
  const effect = obj.useEffect(function() { /* body not rendered: F8690 */ }, []);
  const obj1 = {};
  closure_129_0 = obj1;
  if (arg0.ref) {
    const obj5 = { getCurrentOptions: null };
    obj5.getCurrentOptions = function getCurrentOptions() { /* body not rendered: F8691 */ };
    if (typeof arg0.ref === "function") {
      arg0.ref(obj5);
    } else {
      arg0.ref.current = obj5;
    }
  }
  const obj6 = { value: { location: _location }, children: null };
  const jsx = closure_1_2().jsx;
  const Provider = closure_1_5.ServerContext.Provider;
  obj6.children = closure_1_2().jsx(closure_1_4.CurrentRenderContext.Provider, { value: obj1, children });
  return jsx(Provider, obj6);
}
