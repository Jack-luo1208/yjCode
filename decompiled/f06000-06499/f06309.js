function ToastWrapper(arg0) {
  let SafeAreaView;
  const children = arg0.children;
  const _default = closure_1_3().default;
  if (_default.use(closure_1_6.BottomTabBarHeightContext)) {
    SafeAreaView = closure_1_4().View;
  } else {
    SafeAreaView = closure_1_5().SafeAreaView;
  }
  return closure_1_2().jsx(SafeAreaView, { collapsable: false, style: { flex: 1 }, children });
}
