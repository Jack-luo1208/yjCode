function TagRow(arg0) {
  let xs = arg0.gap;
  const children = arg0.children;
  if (xs >= undefined) {
    xs = closure_1_2.space.xs;
  }
  const obj = { style: { flexDirection: "row", flexWrap: "wrap", gap: xs }, children };
  return closure_1_3.jsx(closure_1_0.View, obj);
}
