function splitLayoutProps(arg0) {
  let outer = null;
  let inner = null;
  if (arg0 != null) {
    const obj = {};
    const obj1 = {};
    const _Object = Object;
    const keys = Object.keys(arg0);
    const iter = keys[Symbol.iterator]();
    const nextResult = iter.next();
    inner = obj1;
    outer = obj;
    while (iter < undefined) {
      let tmp9 = nextResult;
      switch (nextResult) {
        case "margin":
        {
          let tmp10 = nextResult;
          obj[tmp9] = arg0[tmp9];
          continue;
          break;
        }
        case "marginHorizontal":
        {
          let tmp10 = nextResult;
          obj[tmp9] = arg0[tmp9];
          continue;
          break;
        }
        case "marginVertical":
        {
          let tmp10 = nextResult;
          obj[tmp9] = arg0[tmp9];
          continue;
          break;
        }
        case "marginBottom":
        {
          let tmp10 = nextResult;
          obj[tmp9] = arg0[tmp9];
          continue;
          break;
        }
        case "marginTop":
        {
          let tmp10 = nextResult;
          obj[tmp9] = arg0[tmp9];
          continue;
          break;
        }
        case "marginLeft":
        {
          let tmp10 = nextResult;
          obj[tmp9] = arg0[tmp9];
          continue;
          break;
        }
        case "marginRight":
        {
          let tmp10 = nextResult;
          obj[tmp9] = arg0[tmp9];
          continue;
          break;
        }
        case "flex":
        {
          let tmp10 = nextResult;
          obj[tmp9] = arg0[tmp9];
          continue;
          break;
        }
        case "flexGrow":
        {
          let tmp10 = nextResult;
          obj[tmp9] = arg0[tmp9];
          continue;
          break;
        }
        case "flexShrink":
        {
          let tmp10 = nextResult;
          obj[tmp9] = arg0[tmp9];
          continue;
          break;
        }
        case "flexBasis":
        {
          let tmp10 = nextResult;
          obj[tmp9] = arg0[tmp9];
          continue;
          break;
        }
        case "alignSelf":
        {
          let tmp10 = nextResult;
          obj[tmp9] = arg0[tmp9];
          continue;
          break;
        }
        case "height":
        {
          let tmp10 = nextResult;
          obj[tmp9] = arg0[tmp9];
          continue;
          break;
        }
        case "minHeight":
        {
          let tmp10 = nextResult;
          obj[tmp9] = arg0[tmp9];
          continue;
          break;
        }
        case "maxHeight":
        {
          let tmp10 = nextResult;
          obj[tmp9] = arg0[tmp9];
          continue;
          break;
        }
        case "width":
        {
          let tmp10 = nextResult;
          obj[tmp9] = arg0[tmp9];
          continue;
          break;
        }
        case "minWidth":
        {
          let tmp10 = nextResult;
          obj[tmp9] = arg0[tmp9];
          continue;
          break;
        }
        case "maxWidth":
        {
          let tmp10 = nextResult;
          obj[tmp9] = arg0[tmp9];
          continue;
          break;
        }
        case "position":
        {
          let tmp10 = nextResult;
          obj[tmp9] = arg0[tmp9];
          continue;
          break;
        }
        case "left":
        {
          let tmp10 = nextResult;
          obj[tmp9] = arg0[tmp9];
          continue;
          break;
        }
        case "right":
        {
          let tmp10 = nextResult;
          obj[tmp9] = arg0[tmp9];
          continue;
          break;
        }
        case "bottom":
        {
          let tmp10 = nextResult;
          obj[tmp9] = arg0[tmp9];
          continue;
          break;
        }
        case "top":
        {
          let tmp10 = nextResult;
          obj[tmp9] = arg0[tmp9];
          continue;
          break;
        }
        case "transform":
        {
          let tmp10 = nextResult;
          obj[tmp9] = arg0[tmp9];
          continue;
          break;
        }
        case "transformOrigin":
        {
          let tmp10 = nextResult;
          obj[tmp9] = arg0[tmp9];
          continue;
          break;
        }
        case "rowGap":
        {
          let tmp10 = nextResult;
          obj[tmp9] = arg0[tmp9];
          continue;
          break;
        }
        case "columnGap":
        {
          let tmp10 = nextResult;
          obj[tmp9] = arg0[tmp9];
          continue;
          break;
        }
        case "gap":
        {
          let tmp10 = nextResult;
          obj[tmp9] = arg0[tmp9];
          continue;
          break;
        }
        default:
        {
          let tmp11 = nextResult;
          obj1[tmp9] = arg0[tmp9];
          break;
        }
      }
    }
  }
  return { outer, inner };
}
