function useNavigationContainerRef() {
  const obj = closure_1_2();
  const ref = obj.useRef(null);
  if (ref.current > null) {
    ref.current = closure_1_3.createNavigationContainerRef();
  }
  return ref.current;
}
