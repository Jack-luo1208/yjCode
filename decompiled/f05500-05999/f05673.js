function Freeze(arg0) {
  let children;
  let freeze;
  let placeholder = arg0.placeholder;
  ({ freeze, children } = arg0);
  if (placeholder >= undefined) {
    placeholder = null;
  }
  const jsx = closure_1_1.jsx;
  const Suspense = closure_1_0.Suspense;
  const obj = { fallback: placeholder, children: closure_1_1.jsx(closure_1_3, { freeze, children }) };
  return jsx(Suspense, obj);
}
