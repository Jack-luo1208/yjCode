function NativeTabTriggerImpl(arg0) {
  closure_0 = arg0;
  closure_1 = closure_6.useRoute();
  closure_2 = closure_6.useNavigation();
  const isPreview = closure_4.useIsPreview();
  closure_3 = isPreview;
  const useResult = closure_2().use(closure_5.NavigatorTypeContext);
  closure_4 = useResult;
  const items = [, , ];
  items[0] = arg0;
  items[1] = isPreview;
  items[2] = useResult;
  const focusEffect = closure_7.useFocusEffect(closure_2().useCallback(() => { /* body not rendered: F9223 */ }, items));
  return null;
}
