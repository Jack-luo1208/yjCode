function f11140() {
  const tmp = closure_2_0;
  let scrollResponder = null;
  if (closure_2_0.current != null) {
    if (!("scrollToTop" in tmp.current)) {
      if (!("scrollTo" in tmp.current)) {
        if (!("scrollToOffset" in tmp.current)) {
          if (!("scrollResponderScrollTo" in tmp.current)) {
            const current = tmp.current;
            if ("getScrollResponder" in tmp.current) {
              scrollResponder = current.getScrollResponder();
            } else {
              const current2 = tmp.current;
              if ("getNode" in current) {
                scrollResponder = current2.getNode();
              } else {
                scrollResponder = current2;
              }
            }
          }
        }
      }
    }
    scrollResponder = tmp.current;
  }
  const tmp3 = closure_1_1;
  if (tmp3) {
    const tmp4 = closure_1_2;
    if (tmp4) {
      if (scrollResponder) {
        if (!closure_1_0.defaultPrevented) {
          if ("scrollToTop" in scrollResponder) {
            scrollResponder.scrollToTop();
          } else if ("scrollTo" in scrollResponder) {
            scrollResponder.scrollTo({ y: 0, animated: true });
          } else if ("scrollToOffset" in scrollResponder) {
            scrollResponder.scrollToOffset({ offset: 0, animated: true });
          } else if ("scrollResponderScrollTo" in scrollResponder) {
            const result = scrollResponder.scrollResponderScrollTo({ y: 0, animated: true });
          }
        }
      }
    }
  }
}
