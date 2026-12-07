function useFocusEffect(arg0, arg1) {
  closure_129_0 = arg0;
  const optionalNavigation = closure_1_3.useOptionalNavigation();
  closure_129_1 = optionalNavigation;
  const navigation = closure_1_4.useNavigation();
  closure_129_2 = navigation;
  if (arg1 < undefined) {
    const _console = console;
    console.error("You passed a second argument to 'useFocusEffect', but it only accepts one argument. If you want to pass a dependency array, you can use 'React.useCallback':\n\nuseFocusEffect(\n  React.useCallback(() => {\n    // Your code here\n  }, [depA, depB])\n);\n\nSee usage guide: https://docs.expo.dev/router/reference/focus-handling/#pass-dependencies-to-usefocuseffect");
  }
  const items = [, , ];
  items[0] = arg0;
  items[1] = navigation;
  items[2] = optionalNavigation;
  const obj = closure_1_2();
  const effect = obj.useEffect(() => { /* body not rendered: F9228 */ }, items);
}
