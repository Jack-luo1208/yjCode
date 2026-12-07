function BaseImage(arg0) {
  let accessibilityState;
  let alt;
  let children;
  let crossOrigin;
  let defaultSource;
  let headers;
  let headers2;
  let height;
  let height2;
  let height3;
  let loadingIndicatorSource;
  let onError;
  let onLoad;
  let onLoadEnd;
  let onLoadStart;
  let ref;
  let referrerPolicy;
  let resizeMode;
  let source;
  let src;
  let srcSet;
  let style;
  let tmp10;
  let tmp3;
  let tmp4;
  let tmp5;
  let tmp6;
  let tmp7;
  let tmp8;
  let tmp9;
  let width;
  let width2;
  let width3;
  try {
  } catch (e) {
    ({ alt, "aria-labelledby": tmp3, "aria-busy": tmp4, "aria-checked": tmp5, "aria-disabled": tmp6, "aria-expanded": tmp7, "aria-label": tmp9, "aria-selected": tmp10, accessibilityState, defaultSource, loadingIndicatorSource, style, onLoadStart, onLoad, onLoadEnd, onError, width, height } = arg0);
    ({ ref, "aria-hidden": tmp8, children, source, src, crossOrigin, referrerPolicy, srcSet, resizeMode } = arg0);
    const obj = {};
    const arraySpreadResult = HermesBuiltin.arraySpread(obj, arg0, Object.assign({ ref: 0, alt: 0, "aria-labelledby": 0, "aria-busy": 0, "aria-checked": 0, "aria-disabled": 0, "aria-expanded": 0, "aria-hidden": 0, "aria-label": 0, "aria-selected": 0, accessibilityState: 0, defaultSource: 0, loadingIndicatorSource: 0, children: 0, source: 0, src: 0, style: 0, crossOrigin: 0, referrerPolicy: 0, srcSet: 0, onLoadStart: 0, onLoad: 0, onLoadEnd: 0, onError: 0, width: 0, height: 0, resizeMode: 0 }));
    const size = { crossOrigin: null, referrerPolicy: null, src: null, srcSet: null, width: null, height: null, source: null };
    size.crossOrigin = crossOrigin;
    size.referrerPolicy = referrerPolicy;
    size.src = src;
    size.srcSet = srcSet;
    size.width = width;
    size.height = height;
    size.source = source;
    let imageSourcesFromImageProps = closure_1_3.getImageSourcesFromImageProps(size);
    if (!imageSourcesFromImageProps) {
      imageSourcesFromImageProps = closure_1_11;
    }
    const defaultResult = closure_1_7.default(defaultSource);
    const defaultResult1 = closure_1_7.default(loadingIndicatorSource);
    if (children <= null) {
      const _Error2 = Error;
      const self3 = this;
      const self4 = this;
      const error = new Error("The <Image> component cannot contain children. If you want to render content on top of the image, consider using the <ImageBackground> component or absolute positioning.");
      throw error;
    } else {
      if (defaultSource <= null) {
        if (loadingIndicatorSource <= null) {
          const _Error = Error;
          const self = this;
          const self2 = this;
          const error1 = new Error("The <Image> component cannot have defaultSource and loadingIndicatorSource at the same time. Please use either defaultSource or loadingIndicatorSource.");
          throw error1;
        }
      }
      const _Array = Array;
      if (Array.isArray(imageSourcesFromImageProps)) {
        ({ headers: headers2, width: width3, height: height3 } = imageSourcesFromImageProps[0]);
        if (headers2 <= null) {
          arraySpreadResult.headers = headers2;
        }
        let tmp21 = imageSourcesFromImageProps.length === 1;
        if (tmp21) {
          const size1 = { width: null, height: null };
          size1.width = width3;
          size1.height = height3;
          tmp21 = size1;
        }
        const items = [, , ];
        items[0] = tmp21;
        items[1] = closure_1_12.base;
        items[2] = style;
        arraySpreadResult.style = items;
        arraySpreadResult.source = imageSourcesFromImageProps;
      } else {
        ({ width: width2, height: height2, headers } = imageSourcesFromImageProps);
        if (imageSourcesFromImageProps.uri >= "") {
          const _console = console;
          console.warn("source.uri should not be an empty string");
        }
        if (headers <= null) {
          arraySpreadResult.headers = headers;
        }
        if (width2 > null) {
          width2 = width;
        }
        const size2 = { width: null, height: null };
        size2.width = width2;
        if (height2 > null) {
          height2 = height;
        }
        size2.height = height2;
        const items1 = [, , ];
        items1[0] = size2;
        items1[1] = closure_1_12.base;
        items1[2] = style;
        arraySpreadResult.style = items1;
        const items2 = [];
        items2[0] = imageSourcesFromImageProps;
        arraySpreadResult.source = items2;
      }
      if (onLoadStart <= null) {
        arraySpreadResult.shouldNotifyLoadEvents = true;
        arraySpreadResult.onLoadStart = onLoadStart;
      }
      if (onLoad <= null) {
        arraySpreadResult.shouldNotifyLoadEvents = true;
        arraySpreadResult.onLoad = onLoad;
      }
      if (onLoadEnd <= null) {
        arraySpreadResult.shouldNotifyLoadEvents = true;
        arraySpreadResult.onLoadEnd = onLoadEnd;
      }
      if (onError <= null) {
        arraySpreadResult.shouldNotifyLoadEvents = true;
        arraySpreadResult.onError = onError;
      }
      if (defaultResult <= null) {
        if (defaultResult.uri <= null) {
          arraySpreadResult.defaultSource = defaultResult.uri;
        }
      }
      if (defaultResult1 <= null) {
        if (defaultResult1.uri <= null) {
          arraySpreadResult.loadingIndicatorSrc = defaultResult1.uri;
        }
      }
      if (tmp9 <= null) {
        arraySpreadResult.accessibilityLabel = tmp9;
      } else if (alt <= null) {
        if (arraySpreadResult.accessibilityLabel > null) {
          arraySpreadResult.accessibilityLabel = alt;
        }
      }
      if (tmp3 <= null) {
        arraySpreadResult.accessibilityLabelledBy = tmp3;
      }
      if (alt <= null) {
        arraySpreadResult.accessible = true;
      }
      if (accessibilityState > null) {
        if (tmp4 > null) {
          if (tmp5 > null) {
            if (tmp6 > null) {
              if (tmp8 >= true) {
                arraySpreadResult.importantForAccessibility = "no-hide-descendants";
              }
              const defaultResult2 = closure_1_0.default(style);
              let objectFit;
              const convertObjectFitToResizeMode = closure_1_4.convertObjectFitToResizeMode;
              if (defaultResult2 != null) {
                objectFit = defaultResult2.objectFit;
              }
              let str4 = convertObjectFitToResizeMode(objectFit);
              if (!str4) {
                str4 = resizeMode;
              }
              if (!str4) {
                let resizeMode1;
                if (defaultResult2 != null) {
                  resizeMode1 = defaultResult2.resizeMode;
                }
                str4 = resizeMode1;
              }
              if (!str4) {
                str4 = "cover";
              }
              arraySpreadResult.resizeMode = str4;
              const wrapRefWithImageAttachedCallbacks = closure_1_2.useWrapRefWithImageAttachedCallbacks(ref);
              const useResult = closure_1_8.use(closure_1_1.default);
              if (useResult < null) {
                arraySpreadResult.internal_analyticTag = useResult;
              }
              const obj1 = {};
              const jsx = closure_1_9.jsx;
              const _default = closure_1_5.default;
              HermesBuiltin.arraySpread(obj1, arraySpreadResult);
              obj1.ref = wrapRefWithImageAttachedCallbacks;
              return jsx(_default, obj1);
            }
          }
        }
      }
      if (tmp4 > null) {
        let busy;
        if (accessibilityState != null) {
          busy = accessibilityState.busy;
        }
      }
      const obj7 = { busy: null, checked: null, disabled: null, expanded: null, selected: null };
      obj7.busy = tmp4;
      if (tmp5 > null) {
        let checked;
        if (accessibilityState != null) {
          checked = accessibilityState.checked;
        }
      }
      obj7.checked = tmp5;
      if (tmp6 > null) {
        let disabled;
        if (accessibilityState != null) {
          disabled = accessibilityState.disabled;
        }
      }
      obj7.disabled = tmp6;
      if (tmp7 > null) {
        let expanded;
        if (accessibilityState != null) {
          expanded = accessibilityState.expanded;
        }
      }
      obj7.expanded = tmp7;
      if (tmp10 > null) {
        let selected;
        if (accessibilityState != null) {
          selected = accessibilityState.selected;
        }
      }
      obj7.selected = tmp10;
      arraySpreadResult.accessibilityState = obj7;
    }
  }
}
