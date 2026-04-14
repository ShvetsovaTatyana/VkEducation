package com.github.shvetsovaTatyana.vkEducation.listApplications.domain

interface ApplicationsRepository {
  suspend  fun  getAllApplications(): List<Application>
}