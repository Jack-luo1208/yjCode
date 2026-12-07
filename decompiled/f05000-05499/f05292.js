function useFocusEffect(arg0) {
  closure_129_0 = arg0;
  const navigation = closure_1_3.useNavigation();
  closure_129_1 = navigation;
  if (arguments[1] < undefined) {
    const _console = console;
    console.error("You passed a second argument to 'useFocusEffect', but it only accepts one argument. If you want to pass a dependency array, you can use 'React.useCallback':\n\nuseFocusEffect(\n  React.useCallback(() => {\n    // Your code here\n  }, [depA, depB])\n);\n\nSee usage guide: https://docs.expo.dev/versions/latest/sdk/router/#usefocuseffecteffect-do_not_pass_a_second_prop");
  }
  const items = [, ];
  items[0] = arg0;
  items[1] = navigation;
  const obj = closure_1_2();
  const effect = obj.useEffect(() => { /* body not rendered: F8804 */ }, items);
}
