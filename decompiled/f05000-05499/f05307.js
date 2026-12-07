function useComponent(arg0) {
  const ref = closure_3().useRef(arg0);
  closure_0 = ref;
  ref.current = arg0;
  const effect = closure_3().useEffect(() => { /* body not rendered: F8825 */ });
  return closure_3().useRef(() => { /* body not rendered: F8826 */ }).current;
}
