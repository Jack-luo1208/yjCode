function subscribeToVerticalBarEdge(arg0) {
  closure_0 = arg0;
  closure_13.add(arg0);
  if (closure_3.default) {
    const tmp3 = closure_12;
    if (!tmp3) {
      const _default = tmp2.default;
      closure_12 = _default.addListener("onVerticalBarEdgeChange", function() { /* body not rendered: F9089 */ });
      closure_11 = undefined;
    }
  }
  return () => { /* body not rendered: F9090 */ };
}
