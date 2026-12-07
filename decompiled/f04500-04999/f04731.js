function RootLayout() {
  const obj = { children: null };
  const jsx = closure_1_5.jsx;
  const SafeAreaProvider = closure_1_2.SafeAreaProvider;
  const obj1 = { children: closure_1_5.jsx(closure_1_8, {}) };
  obj.children = closure_1_5.jsx(closure_1_3.AppProvider, obj1);
  return jsx(SafeAreaProvider, obj);
}
