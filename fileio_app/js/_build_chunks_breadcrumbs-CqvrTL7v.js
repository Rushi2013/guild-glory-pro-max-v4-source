import{y as m,K as d,q as i,s as u}from"./exports-CVCbokDL.js";const b=100;function B(s,r){const e=m(),c=d();if(!e)return;const{beforeBreadcrumb:a=null,maxBreadcrumbs:o=b}=e.getOptions();if(o<=0)return;const n={timestamp:u(),...s},t=a?i(()=>a(n,r)):n;t!==null&&(e.emit&&e.emit("beforeAddBreadcrumb",t,r),c.addBreadcrumb(t,o))}export{B as a};
!function(){try{var e="undefined"!=typeof window?window:"undefined"!=typeof global?global:"undefined"!=typeof self?self:{},n=(new Error).stack;n&&(e._sentryDebugIds=e._sentryDebugIds||{},e._sentryDebugIds[n]="bff34e83-3b6f-5515-b3d4-073c5871188e")}catch(e){}}()
//# debugId=bff34e83-3b6f-5515-b3d4-073c5871188e
//# sourceMappingURL=breadcrumbs-CqvrTL7v.js.map
