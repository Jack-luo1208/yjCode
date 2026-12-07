function AnimatedItemContainer(arg0) {
  let EnterTransition;
  let ExitTransition;
  let children;
  let visible;
  ({ visible, children } = arg0);
  const expoUI = closure_1_3.requireExpoUI("Stack.Toolbar on Android requires '@expo/ui'. Install it with `npx expo install @expo/ui` and rebuild your app.").expoUI;
  ({ EnterTransition, ExitTransition } = expoUI);
  const AnimatedVisibility = expoUI.AnimatedVisibility;
  const obj = { enterTransition: null, exitTransition: null, visible: null, children: null };
  const jsx = closure_1_2().jsx;
  const scaleInResult = EnterTransition.scaleIn();
  obj.enterTransition = scaleInResult.plus(EnterTransition.expandIn());
  const scaleOutResult = ExitTransition.scaleOut();
  obj.exitTransition = scaleOutResult.plus(ExitTransition.shrinkOut());
  obj.visible = visible;
  obj.children = children;
  return jsx(AnimatedVisibility, obj);
}
