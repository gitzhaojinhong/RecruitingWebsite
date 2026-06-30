import { createRouter, createWebHistory } from 'vue-router'
import LoginPage from '../views/LoginPage.vue'
import HomePage from '../views/HomePage.vue'
import HrHomePage from '../views/HrHomePage.vue'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/',
      redirect: '/login'
    },
    {
      path: '/login',
      name: 'Login',
      component: LoginPage
    },
    {
      path: '/home',
      name: 'Home',
      component: HomePage,
      children: [
        {
          path: '',
          name: 'HomeContent',
          component: () => import('../views/HomeContent.vue')
        },
        {
          path: 'jobs',
          name: 'Jobs',
          component: () => import('../views/JobPage.vue')
        },
        {
          path: 'jobs/:id',
          name: 'JobDetail',
          component: () => import('../views/JobDetail.vue')
        },
        {
          path: 'companies',
          name: 'Companies',
          component: () => import('../views/CompanyPage.vue')
        },
        {
          path: 'companies/:id',
          name: 'CompanyDetail',
          component: () => import('../views/CompanyDetail.vue')
        },
        {
          path: 'profile',
          name: 'Profile',
          component: () => import('../views/PersonalCenter.vue'),
          redirect: '/home/profile/info',
          children: [
            {
              path: 'info',
              name: 'PersonalInfo',
              component: () => import('../views/PersonalInfo.vue')
            },
            {
              path: 'resume',
              name: 'MyResume',
              component: () => import('../views/MyResume.vue')
            },
            {
              path: 'resume/create',
              name: 'MyResumeCreate',
              component: () => import('../views/MyResumeEdit.vue')
            },
            {
              path: 'resume/:id',
              name: 'MyResumeEdit',
              component: () => import('../views/MyResumeEdit.vue'),
              props: true
            },
            {
              path: 'delivery',
              name: 'DeliveryRecord',
              component: () => import('../views/DeliveryRecord.vue')
            },
            {
              path: 'interview',
              name: 'InterviewNotice',
              component: () => import('../views/InterviewNotice.vue')
            },
            {
              path: 'interview/:id',
              name: 'InterviewDetail',
              component: () => import('../views/InterviewDetail.vue'),
              props: true
            }
          ]
        },
        {
          path: 'ai-chat',
          name: 'AiChat',
          component: () => import('../views/AiChat.vue')
        }
      ]
    },
    {
      path: '/hr',
      name: 'HrHome',
      component: HrHomePage,
      redirect: '/hr/jobs',
      children: [
        {
          path: 'jobs',
          name: 'HrJobs',
          component: () => import('../views/HrJobPage.vue')
        },
        {
          path: 'jobs/create',
          name: 'HrJobCreate',
          component: () => import('../views/HrJobCreate.vue')
        },
        {
          path: 'jobs/:id',
          name: 'HrJobDetail',
          component: () => import('../views/HrJobDetail.vue'),
          props: true
        },
        {
          path: 'applications',
          name: 'HrApplications',
          component: () => import('../views/HrApplicationPage.vue')
        },
        {
          path: 'applications/:id',
          name: 'HrApplicationDetail',
          component: () => import('../views/HrApplicationDetail.vue'),
          props: true
        },
        {
          path: 'interviews',
          name: 'HrInterviews',
          component: () => import('../views/HrInterviewPage.vue')
        },
        {
          path: 'interviews/:id',
          name: 'HrInterviewDetail',
          component: () => import('../views/HrInterviewDetail.vue'),
          props: true
        },
        {
          path: 'center',
          name: 'HrCenter',
          component: () => import('../views/HrCompanyCenter.vue'),
          redirect: '/hr/center/company',
          children: [
            {
              path: 'company',
              name: 'HrCompanyInfo',
              component: () => import('../views/HrCompanyInfo.vue')
            },
            {
              path: 'info',
              name: 'HrPersonalInfo',
              component: () => import('../views/HrPersonalInfo.vue')
            }
          ]
        }
      ]
    }
  ]
})

export default router
