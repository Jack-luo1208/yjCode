function usePreviewActivationPath() {
  let tmp4;
  const router = closure_4.useRouter();
  closure_0 = router;
  const id = closure_2().useId();
  closure_1 = id;
  closure_2 = closure_2().useRef(0);
  closure_3 = closure_2().useRef(undefined);
  const state = closure_2().useState();
  [tmp4, ] = state;
  closure_5 = closure_2().useEffectEvent(function() { /* body not rendered: F9663 */ });
  const effect = closure_2().useEffect(function() { /* body not rendered: F9664 */ }, []);
  const callback = closure_2().useCallback(() => { /* body not rendered: F9665 */ }, []);
  const items = [, ];
  items[0] = id;
  items[1] = router.prefetch;
  const items1 = [, , ];
  items1[0] = tmp4;
  items1[1] = closure_2().useCallback(() => { /* body not rendered: F9666 */ }, items);
  items1[2] = callback;
  return items1;
}
