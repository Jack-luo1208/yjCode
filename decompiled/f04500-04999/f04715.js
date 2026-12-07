function App() {
  const obj = { children: null };
  const jsx = closure_1_2().jsx;
  const Provider = closure_1_5.Head.Provider;
  const obj1 = { context: null };
  const jsx2 = closure_1_2().jsx;
  const ExpoRoot = closure_1_4.ExpoRoot;
  obj1.context = closure_1_3().ctx;
  obj.children = jsx2(ExpoRoot, obj1);
  return jsx(Provider, obj);
}
